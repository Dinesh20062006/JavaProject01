package JavaAssigment15;

public class SchedulerService 
{
Post[] posts;
private Channel[] channels;
private int postCount;
private int channelCount;

public SchedulerService(int maxPosts, int maxChannels) 
{
   posts = new Post[maxPosts];
   channels = new Channel[maxChannels];
   postCount = 0;
   channelCount = 0;
}

public void addChannel(Channel channel) 
{
   if (channelCount < channels.length) 
   {
       channels[channelCount++] = channel;
   }
}

public void createPost(String postId, String content, String scheduledTime, Channel channel) 
{
   if (postCount < posts.length) 
   {
       Post post = new Post(postId, content, scheduledTime, channel, "Scheduled");
       posts[postCount++] = post;
   }
}

public void schedule(Post post) 
{
   post.setStatus("Scheduled");
}

public void schedule(Post post, String recurrence) 
{
   post.setStatus("Scheduled with recurrence: " + recurrence);
}

public boolean publish(Post post) 
{
   if (post.getChannel().validate(post)) 
   {
       return post.getChannel().publish(post);
   }
   post.setStatus("Failed - Validation Error");
   return false;
}

public void listByChannel(Channel channel) 
{
   for (int i = 0; i < postCount; i++) 
   {
       if (posts[i].getChannel().equals(channel)) 
       {
           System.out.println("Post ID: " + posts[i].getPostId() + ", Content: " + posts[i].getContent() + ", Status: " + posts[i].getStatus());
       }
   }
}

public void listByStatus(String status) 
{
   for (int i = 0; i < postCount; i++) 
   {
       if (posts[i].getStatus().equals(status)) 
       {
           System.out.println("Post ID: " + posts[i].getPostId() + ", Content: " + posts[i].getContent() + ", Channel: " + posts[i].getChannel().getName());
       }
   }
}

public void showPublishSuccessRate() 
{
   int successful = 0;
   for (int i = 0; i < postCount; i++) 
   {
       if (posts[i].getStatus().equals("Published")) 
       {
           successful++;
       }
   }
   double rate = (double) successful / postCount * 100;
   System.out.println("Success Rate: " + rate + "%");
}

public Post getPost(int index) 
{
 if (index >= 0 && index < postCount) 
 {
     return posts[index];
 }
 return null;
}

public int getPostCount() 
{
 return postCount;
}
}
