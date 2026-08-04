class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch : s.toCharArray())
        {
            if(ch != ']')
            st.push(ch);
            else
            {
                //get the substring
                StringBuilder sb = new StringBuilder();
                while(st.peek() != '[')
                {
                    sb.append(st.pop());
                }

                //remove '['
                st.pop();

                //now get the number
                int k = 0;
                int base = 1;
                //now get the number
                while(!st.isEmpty() && Character.isDigit(st.peek()))
                {
                    k = (st.pop() - '0') * base + k;
                    base = base * 10;
                }

                //pushing the character into the stack from stringBuilder but in original order as if we push it as it is so it will go reversed character but we want to push it in og order
                while(k-- > 0) //repeat the decoded string 'k' times 
                {
                    for(int i = sb.length() - 1; i>=0; i--)
                    {
                        st.push(sb.charAt(i));
                    }
                }

            }
        }

        //now storing it in result char, but we have started from 'st.size() - 1' as in our stack also the final lengthed charcter(ex. 2[ab] --> abab) has gone down the stack and it if we pop form stack so we will get the first string as out first result so we have to start the loop from bottom of the stack, so we can get the perfect sequence final answer
        //all game is of how we are printing at every stage
        char[] result = new char[st.size()];
        for(int i = st.size() - 1; i>=0; i--)
        {
            result[i] = st.pop();
        }
        return new String(result);
    }
}