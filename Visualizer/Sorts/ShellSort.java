package Visualizer.Sorts;

import Visualizer.*;

public class ShellSort implements Runnable {

	private Integer[] toBeSorted;
	private VisualizerFrame frame;
	private boolean fast;

	public ShellSort(Integer[] toBeSorted, VisualizerFrame frame, boolean fast) {
		this.toBeSorted = toBeSorted;
		this.frame = frame;
		this.fast = fast;
	}

	@Override
	public void run() {
		if (fast) {
			sortFast();
		} else {
			sortSlow();
		}
		SortingVisualizer.isSorting = false;
	}

	private void sortFast() {
		int temp, j;
		for(int gap = toBeSorted.length/2; gap > 0; gap /= 2) {
			for(int i = gap; i < toBeSorted.length; i++) {
				temp = toBeSorted[i];
				for (j = i; j >= gap && temp < toBeSorted[j-gap]; j -= gap) {
					toBeSorted[j] = toBeSorted[j-gap];
				}
				toBeSorted[j] = temp;
			}
			frame.reDrawArray(toBeSorted);
			try {
				Thread.sleep(SortingVisualizer.sleep);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	private void sortSlow() {
		int temp, j;
		for(int gap = toBeSorted.length/2; gap > 0; gap /= 2) {
			for(int i = gap; i < toBeSorted.length; i++) {
				temp = toBeSorted[i];
				for (j = i; j >= gap && temp < toBeSorted[j-gap]; j -= gap) {
					toBeSorted[j] = toBeSorted[j-gap];
					frame.reDrawArray(toBeSorted, i, j);
					try {
						Thread.sleep(SortingVisualizer.sleep);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				toBeSorted[j] = temp;
			}
		}
	}
}


//package Visualizer.Sorts;
//
//import Visualizer.SortingVisualizer;
//
//public class ShellSort implements Runnable{
//
//	public void run() {
//		int temp = 0;
//		Integer[] toBeSorted = SortingVisualizer.toBeSorted;
//		int j = 0;
//
//		for(int gap = toBeSorted.length/2; gap > 0; gap/=2){
//			for(int i = gap; i<toBeSorted.length; i++){
//				temp = toBeSorted[i];
//				for (j = i; j>=gap && temp<toBeSorted[j-gap]; j -= gap){
//					toBeSorted[j] = toBeSorted[j-gap];
//					SortingVisualizer.frame.reDrawArray(toBeSorted, i, j);
//					try {
//						Thread.sleep(SortingVisualizer.sleep);
//					} catch (InterruptedException e) {
//						e.printStackTrace();
//					}
//				}
//				toBeSorted[j] = temp;
//			}
//		}
//
//		SortingVisualizer.isSorting=false;
//	}
//}
