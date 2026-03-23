namespace SentryDemoApp;

public partial class MainPage : ContentPage
{
	int count = 0;

	public MainPage()
	{
		InitializeComponent();
	}

	private void OnCrashClicked(object sender, EventArgs e)
	{
	    string x = null;
	    var length = x.Length; // NullReferenceException
	}
}
