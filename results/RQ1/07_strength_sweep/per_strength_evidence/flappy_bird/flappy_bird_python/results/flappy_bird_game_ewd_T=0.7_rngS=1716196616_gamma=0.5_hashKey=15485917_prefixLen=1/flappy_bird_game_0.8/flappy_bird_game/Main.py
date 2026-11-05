"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard dimensions
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run the game for several steps
    for step in range(20):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to demonstrate bird movement
        if step % 5 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Advance the game state
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Stop if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    print("\nFinal game state:")
    final_state = game.get_state()
    print(f"  Final score: {final_state['score']}")
    print(f"  Final state: {final_state['state']}")
    
    # Reset and run another short simulation
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")


if __name__ == "__main__":
    main()