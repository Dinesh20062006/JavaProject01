package JavaAssigment15;

public class TwitterChannel extends Channel
{
	public TwitterChannel(String channelId, String name, int rateLimits, String status) 
	    {
		   super(channelId, name, rateLimits, status);
		}

		@Override
		public boolean validate(Post post) 
		{
		   return post.getContent().length() <= 280;
		}

		@Override
		public boolean publish(Post post) 
		{
		   if (publishCount < rateLimits)
		   {
		       publishCount++;
		       post.setStatus("Published");
		       return true;
		   }
		   post.setStatus("Failed - Rate Limit Exceeded");
		   return false;
		}
		}

