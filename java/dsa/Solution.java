package DSA;

import java.util.List;

public class Solution {
    public int[] countMentions(int noUsers, List<List<String>> events) {

        events.sort((a, b) -> {
            int ta = Integer.parseInt(a.get(1));
            int tb = Integer.parseInt(b.get(1));
            if (ta != tb) return Integer.compare(ta, tb);

            boolean aOff = a.get(0).equals("OFFLINE");
            boolean bOff = b.get(0).equals("OFFLINE");
            if (aOff && !bOff) return -1;
            if (!aOff && bOff) return 1;
            return 0;
        });

        int[] userUptime = new int[noUsers];
        int[] calls = new int[noUsers];

        for (List<String> event : events) {
            String type = event.get(0);
            int ts = Integer.parseInt(event.get(1));

            if (type.equals("OFFLINE")) {
                int id = Integer.parseInt(event.get(2));
                userUptime[id] +=  60;
            } else if (type.equals("MESSAGE")) {
                String men = event.get(2).strip();

                if (men.equals("HERE")) {
                    for (int i = 0; i < noUsers; i++) {
                        if (userUptime[i] <= ts) calls[i]++;
                    }
                } else if (men.equals("ALL")) {
                    for (int i = 0; i < noUsers; i++) calls[i]++;
                } else {
                    String[] called = men.split(" ");
                    for (String mentioned : called) {
                        int id = Integer.parseInt(mentioned.substring(2));
                        if (userUptime[id] <= ts) calls[id]++;
                    }
                }
            }
        }
        return calls;
    }
}
