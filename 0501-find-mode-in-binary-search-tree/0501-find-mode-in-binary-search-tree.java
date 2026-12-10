class Solution {
    HashMap<Integer, Integer> map = new HashMap<>();

    public int[] findMode(TreeNode root) {
        count(root);

        int max = 0;

        for (int val : map.values()) {
            max = Math.max(max, val);
        }

        List<Integer> list = new ArrayList<>();

        for (int key : map.keySet()) {
            if (map.get(key) == max) {
                list.add(key);
            }
        }

        return list.stream().mapToInt(i -> i).toArray();
    }

    void count(TreeNode root) {
        if (root == null) return;

        map.put(root.val, map.getOrDefault(root.val, 0) + 1);

        count(root.left);
        count(root.right);
    }
}