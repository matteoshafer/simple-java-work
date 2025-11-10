import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.*;

import java.io.IOException;

public class Lab2mapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
    @Override
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] things = value.toString().trim().split(",");
        int quantity = Integer.parseInt(things[3].replace("[^0-9.]", ""));
        int product = Integer.parseInt(things[2].replace("[^0-9.]", ""));
        String date = things[1];
        context.write(new Text(date), new DoubleWritable(1.0));
    }
}
