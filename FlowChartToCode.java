public class FlowChartToCode {
  
  int score  = 200;
  double rate = 1.5;
  String name = "Ada";
   
  double total = score * rate + 10 - 4;
   
  if (total > 250) {
      System.out.println(name + " is above");
  } else {
      System.out.println(name + " is below");
  }
}
