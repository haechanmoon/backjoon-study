class Solution {
    /*
    야, 이거는 있잖아 그니까 하나둘 세 개를 골랐을때 위치가 계속 높아져야 되고 갑도 높아져야 된다. 이거잖아 그게 이제 트리 플렛 이라고 부르는데.
    이제 그러니까 그게 그니깐 그 위로 올라가면 그렇게 하는 거지 근데 이게 중요한 게 시간 복잡도가 왜 엔이란 말이야 그러면은 어떤 자료 구조를 써야 될까?
    이런 거는 내가 봤을 때 아 이거 쉽지 않네 어떻게 하면은 잘 풀 수 있을까 이거는 생각을 좀 해 봐야 돼
    야 이거 그거다. 방금 했던거 아니냐? 
    point the middle number of nums[x];
    if there has lower num in lefts || if there has bigger num in rights ==> return true;
    this time complexity is O(n) space complexity is O(1);

        

    */
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for(int num : nums){
            if(num<=first){
                first = num;
            } else if(num<=second){
                second = num;
            } else{
                return true;
            }
        }
        return false;
    }
}