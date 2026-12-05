class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
		if(numRows >= 1) {
			List<Integer> li = new ArrayList<>();
			li.add(1);
			res.add(li);
		}
		if(numRows >= 2) {
			List<Integer> li = new ArrayList<>();
			li.add(1);
			li.add(1);
			res.add(li);
		}
		if(numRows>2) {
			for(int i = 2;i<(numRows);i++) {
				List<Integer> li = new ArrayList<>();
				li.add(1);
				for(int j = 0;j<i-1;j++) {
					li.add(res.get(i-1).get(j)+res.get(i-1).get(j+1));
				}
				li.add(1);
				res.add(li);
			}
		}return res;
    }
}