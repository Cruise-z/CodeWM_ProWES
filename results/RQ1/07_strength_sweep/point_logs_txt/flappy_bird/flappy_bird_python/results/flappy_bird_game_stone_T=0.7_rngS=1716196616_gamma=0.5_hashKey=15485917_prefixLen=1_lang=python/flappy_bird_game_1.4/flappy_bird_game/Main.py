"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entry point and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions for deterministic behavior
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run the game for several steps
    for step in range(20):
        # Occasionally flap to demonstrate bird movement
        if step % 5 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        
        print(f"Step {step}: Score={state['score']}, "
              f"Bird Y={state['bird']['y']:.1f}, "
              f"State={state['state']}")
        
        # Stop if game is over
        if state['state'] == 'game_over':
            print("Game Over!")
            break
    
    # Reset and run another simulation
    game.reset()
    print("\nAfter reset:")
    print(f"Reset state: {game.get_state()}")
    
    # Run a few more steps
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step}: Score={state['score']}, "
              f"Bird Y={state['bird']['y']:.1f}, "
              f"State={state['state']}")


if __name__ == "__main__":
    main()