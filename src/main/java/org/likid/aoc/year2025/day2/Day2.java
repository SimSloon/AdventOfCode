package org.likid.aoc.year2025.day2;

import org.likid.aoc.util.AbstractDay;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;
import java.math.BigInteger;

public class Day2 extends AbstractDay<Long, Long> {

    List<Range> ranges;

    public Day2(List<String> data) {
        super(data);
        ranges = Arrays.stream(data.getFirst().split(",")).map(Range::from).toList();
    }

    @Override
    public Long ex1() {
        return ranges.stream().mapToLong(r -> r.invalidIds().stream().mapToLong(Long::longValue).sum()).sum();
    }

    @Override
    public Long ex2() {
        return ranges.stream().mapToLong(r -> r.invalidIdsPart2().stream().mapToLong(Long::longValue).sum()).sum();
    }

    private record Range(long firstID, long lastID) {

        private static Range from(String ids) {
            String[] id = ids.split("-");
            return new Range(Long.parseLong(id[0]), Long.parseLong(id[1]));
        }

        public List<Long> invalidIds() {
            // Génère tous les nombres de la forme 'base' concatené avec 'base' (pas de zéros au début)
            List<Long> result = new ArrayList<>();
            long min = firstID;
            long max = lastID;
            if (min > max) {
                return result;
            }
            int maxDigits = String.valueOf(max).length();
            // k = longueur de la "base"
            for (int k = 1; k * 2 <= maxDigits; k++) {
                // pow10 = 10^k
                long pow10 = 1;
                for (int i = 0; i < k; i++) {
                    pow10 *= 10L;
                }
                long multiplier = pow10 + 1L; // value = base * (10^k + 1)

                // bornes des bases possibles
                long baseLowerByValue = (min + multiplier - 1) / multiplier; // ceil(min / multiplier)
                long baseUpperByValue = max / multiplier;
                long baseMinAllowed = pow10 / 10L; // 10^(k-1), pour éviter les bases avec zéro en tête
                long baseMaxAllowed = pow10 - 1;   // 10^k - 1

                long start = Math.max(baseLowerByValue, baseMinAllowed);
                long end = Math.min(baseUpperByValue, baseMaxAllowed);
                if (start > end) {
                    continue;
                }
                for (long base = start; base <= end; base++) {
                    long value = base * multiplier;
                    if (value >= min && value <= max) {
                        result.add(value);
                    }
                }
            }
            return result;
        }

        public List<Long> invalidIdsPart2() {
            // Génère tous les nombres qui sont une répétition d'une base k fois t>=2 (p.ex. base=123, t=3 -> 123123123)
            Set<Long> results = new HashSet<>();
            long min = firstID;
            long max = lastID;
            if (min > max) {
                return new ArrayList<>();
            }

            int maxDigits = String.valueOf(max).length();

            for (int k = 1; k <= maxDigits; k++) {
                for (int t = 2; k * t <= maxDigits; t++) {
                    // s = (10^(k*t) - 1) / (10^k - 1)
                    BigInteger pow10k = BigInteger.TEN.pow(k);
                    BigInteger pow10kt = BigInteger.TEN.pow(k * t);
                    BigInteger numerator = pow10kt.subtract(BigInteger.ONE);
                    BigInteger denominator = pow10k.subtract(BigInteger.ONE);
                    if (denominator.equals(BigInteger.ZERO)) {
                        continue; // shouldn't happen for k>=1
                    }
                    BigInteger s = numerator.divide(denominator);

                    BigInteger minBI = BigInteger.valueOf(min);
                    BigInteger maxBI = BigInteger.valueOf(max);

                    BigInteger baseLowerBI = minBI.add(s).subtract(BigInteger.ONE).divide(s); // ceil(min / s)
                    BigInteger baseUpperBI = maxBI.divide(s);

                    BigInteger baseMinAllowedBI = (k == 1) ? BigInteger.ONE : BigInteger.TEN.pow(k - 1);
                    BigInteger baseMaxAllowedBI = pow10k.subtract(BigInteger.ONE);

                    BigInteger startBI = baseLowerBI.max(baseMinAllowedBI);
                    BigInteger endBI = baseUpperBI.min(baseMaxAllowedBI);
                    if (startBI.compareTo(endBI) > 0) {
                        continue;
                    }

                    long start = startBI.longValue();
                    long end = endBI.longValue();
                    for (long base = start; base <= end; base++) {
                        BigInteger valBI = BigInteger.valueOf(base).multiply(s);
                        long val;
                        try {
                            val = valBI.longValueExact();
                        } catch (ArithmeticException ex) {
                            // overflow or not representable as long
                            continue;
                        }
                        if (val >= min && val <= max) {
                            results.add(val);
                        }
                    }
                }
            }

            List<Long> list = new ArrayList<>(results);
            Collections.sort(list);
            return list;
        }
    }
}
