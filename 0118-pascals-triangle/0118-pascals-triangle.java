class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> l = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> r = new ArrayList<>();

            r.add(1);

            if (i > 0) {

                List<Integer> p = l.get(i - 1); // to get previous row

                for (int j = 1; j < i; j++) {

                    r.add(p.get(j - 1) + p.get(j));
                }

                r.add(1);
            }

            l.add(r);

        }

        return l;
    }
}