class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i <= numRows - 1; i++) {

            ArrayList<Integer> row = new ArrayList<>();

            row.add(1);

          
            if (i > 0) {

                List<Integer> previous = result.get(i - 1);

                for (int j = 1; j < i; j++) {
                    row.add(previous.get(j - 1) + previous.get(j));
                }
            }


            if (i > 0) {
                row.add(1);
            }

            result.add(row);
        }

        return result;
    }
}