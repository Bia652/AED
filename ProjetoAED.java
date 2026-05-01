package AEDprojeto;
import java.io.*;
import java.util.*;

class Final {
    public static void main(String[] args) {
        InputReader in = new InputReader(System.in);
        PrintWriter out = new PrintWriter(System.out);
        //Q1
        TreeSet <Flight1> tree = new TreeSet <> (new FlightComparator());
        //Q2 AND Q3
        HashMap <String, ArrayList<String>>flights = new HashMap <>();
        //Q3 
        HashMap <String,Integer> dest_alcancaveis=new HashMap<>();

        int n = in.nextInt ();
        for (int i = 0; i < n; i++){
            String [] info = in.nextLine ().split (",");
            //Q1
            Flight1 f = new Flight1 (Integer.parseInt (info[6]), Integer.parseInt (info [0]), Integer.parseInt (info [1]), Integer.parseInt (info [2]), info [13]);
            tree.add (f);
            //Q2 AND Q3
            String origin = info [12];
			String destiny = info [13];
			if (!flights.containsKey (origin)) 
				flights.put(origin, new ArrayList <>());
			
			flights.get(origin).add(destiny);
			dest_alcancaveis.put(destiny, 1);
        }

        int numQ = in.nextInt ();
        for (int i = 0; i < numQ; i++){
        	String task = in.nextLine ();
            String [] task0=task.split(",");
            if(task0[0].equals("Q1"))
                doTask1 (task, tree, out);
            else if(task0[0].equals("Q2"))
                doTask2(task,flights,out);
            else 
            	out.println(doTask3(flights, task.split(",")[1], task.split(",")[2],dest_alcancaveis));
        }
        out.close ();
    }

    public static void doTask1 (String task, TreeSet <Flight1> tree, PrintWriter out){
        String [] info = task.split (",");
        String city = info [1];
        int year = Integer.parseInt (info [2]);
        int month = Integer.parseInt (info [3]);
        int day = Integer.parseInt (info [4]);
        Flight1 searchFlight = new Flight1 (2359, year, month, day, city);
        Flight1 flightRes = tree.floor (searchFlight);
        if (flightRes != null && flightRes.dest.equals(city) && flightRes.year == year && flightRes.month == month && flightRes.day == day) {
            out.println (flightRes.arr_time);
        }
        else {
            out.println ("no flight");
        }
    }

    public static void doTask2 (String task,HashMap <String, ArrayList <String>> map, PrintWriter out){
        String [] info = task.split (",");
        String city = info [1];
        TreeSet<String> visited = new TreeSet<String>();
		Queue<String> fila = new LinkedList<>();
		visited.add(city);
		fila.add(city);
		while (!fila.isEmpty()){
			String s = fila.poll();
			if(map.containsKey(s))
				for (String u:map.get(s))
					if(!visited.contains(u)) {
						visited.add(u);
						fila.add(u);
					}
		}
		for(String u:visited)
			if(!u.equals(city))
			out.println(city+" "+u);
	}	
    static String doTask3(HashMap <String, ArrayList<String>> voos, String origem, String destino, HashMap <String,Integer>dest_alcancaveis) {
		if(!dest_alcancaveis.containsKey(destino))
			return (origem +" "+destino+" no connection");
		
		HashMap <String, Integer> distancias = new HashMap <>();
		Queue<String> fila = new LinkedList<>();
		distancias.put(origem,-1);
		fila.add(origem);
		while(!fila.isEmpty()) {
			String w = fila.poll();
			if(voos.containsKey(w)) {
				for(String u: voos.get(w)) {
					if (!distancias.containsKey(u)) {
						distancias.put(u, distancias.get(w)+1);
						fila.add(u);
					}
					if(u.equals(destino)) 
						return(origem+" "+destino+" "+ distancias.get(u));
					
				}
			}
		}
		return(origem +" "+destino+" no connection");
		
	}
	
    static class InputReader {
        public BufferedReader reader;
        public StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream));
            tokenizer = null;
        }

        public String nextLine() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt (){
        	String line = nextLine();
            return Integer.parseInt (line.trim());
        }
    }
}
class Flight1 {
    int arr_time, year, month, day;
    String dest;

    public Flight1 (){   
    }

    public Flight1 (int arr_time, int year, int month, int day, String dest){
        this.arr_time = arr_time;
        this.year = year;
        this.month = month;
        this.day = day;
        this.dest = dest;
    } 

    public String toString (){
        return "Arrival time: " + arr_time + ", date: " + day + "/" + month + "/" + year + ", destiny: " + dest;
    }
}

class FlightComparator implements Comparator<Flight1> {
    public int compare(Flight1 a, Flight1 b) {
        if (!a.dest.equals(b.dest)) {
            return a.dest.compareTo(b.dest);
        } else if (a.year != b.year) {
            return a.year - b.year;
        } else if (a.month != b.month) {
            return a.month - b.month;
        } else if (a.day != b.day) {
            return a.day - b.day;
        } else {
            return a.arr_time - b.arr_time;
        }
    }
}