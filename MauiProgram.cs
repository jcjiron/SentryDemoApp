using Microsoft.Extensions.Logging;
using Sentry;

namespace SentryDemoApp;

public static class MauiProgram
{
	public static MauiApp CreateMauiApp()
	{
		var builder = MauiApp.CreateBuilder();
		builder
			.UseMauiApp<App>()
			.UseSentry(options =>
			{
				 options.Dsn = ""; // Your DSN here
                options.Debug = true;
                options.TracesSampleRate = 1.0;
			})
			.ConfigureFonts(fonts =>
			{
				fonts.AddFont("OpenSans-Regular.ttf", "OpenSansRegular");
				fonts.AddFont("OpenSans-Semibold.ttf", "OpenSansSemibold");
			});


		builder.Logging.AddDebug();
		return builder.Build();
	}
}
