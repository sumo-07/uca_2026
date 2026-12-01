#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include<signal.h>

// the SIGQUIT works in Linux
// a single handler can handle multiple signals
static void sigHandler(int sig) {
    if(sig == SIGINT) {
        printf("Hello World\n"); // instead of termination, it will print this
        return;
    }

    printf("SIGQUIT");
    exit(0);

} 


int main() {
    signal(SIGINT, sigHandler);
    signal(SIGQUIT, sigHandler);
    

    for(int i=0; i < 3; i++) {
        printf("Hello\n");
        sleep(5); // 5 sec ka break
    }
}