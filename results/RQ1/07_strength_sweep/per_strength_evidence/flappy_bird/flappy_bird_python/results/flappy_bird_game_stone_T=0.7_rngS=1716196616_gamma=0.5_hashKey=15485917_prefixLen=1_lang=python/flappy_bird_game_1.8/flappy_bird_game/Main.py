"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple demonstration of the Flappy Bird game."""
    # Initialize game with standard dimensions and parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Perform a flap action occasionally
        if step == 3:
            game.flap()
            print("  Bird flapped!")
        
        # Advance the game by one step
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    # Reset and demonstrate reset functionality
    game.reset()
    print("\nAfter reset:")
    print(f"  Initial state: {game.get_state()}")


if __name__ == "__main__":
    main()