package crc64d6ffa46988e9e3ab;


public class DotnetReplayBreadcrumbConverter
	extends io.sentry.android.replay.DefaultReplayBreadcrumbConverter
	implements
		mono.android.IGCUserPeer,
		io.sentry.ReplayBreadcrumbConverter
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_convert:(Lio/sentry/Breadcrumb;)Lio/sentry/rrweb/RRWebEvent;:GetConvert_Lio_sentry_Breadcrumb_Handler\n" +
			"";
		mono.android.Runtime.register ("Sentry.Android.DotnetReplayBreadcrumbConverter, Sentry", DotnetReplayBreadcrumbConverter.class, __md_methods);
	}

	public DotnetReplayBreadcrumbConverter ()
	{
		super ();
		if (getClass () == DotnetReplayBreadcrumbConverter.class) {
			mono.android.TypeManager.Activate ("Sentry.Android.DotnetReplayBreadcrumbConverter, Sentry", "", this, new java.lang.Object[] {  });
		}
	}

	public DotnetReplayBreadcrumbConverter (io.sentry.SentryOptions p0)
	{
		super (p0);
		if (getClass () == DotnetReplayBreadcrumbConverter.class) {
			mono.android.TypeManager.Activate ("Sentry.Android.DotnetReplayBreadcrumbConverter, Sentry", "Sentry.JavaSdk.SentryOptions, Sentry.Bindings.Android", this, new java.lang.Object[] { p0 });
		}
	}

	public io.sentry.rrweb.RRWebEvent convert (io.sentry.Breadcrumb p0)
	{
		return n_convert (p0);
	}

	private native io.sentry.rrweb.RRWebEvent n_convert (io.sentry.Breadcrumb p0);

	private java.util.ArrayList refList;
	public void monodroidAddReference (java.lang.Object obj)
	{
		if (refList == null)
			refList = new java.util.ArrayList ();
		refList.add (obj);
	}

	public void monodroidClearReferences ()
	{
		if (refList != null)
			refList.clear ();
	}
}
