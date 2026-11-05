"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the game flow
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Simulate a flap every other step
        if step % 2 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Advance the game state
        game.step()
        
        # Print current state
        state = game.get_state()
        print(f"  State: {state['state']}")
        print(f"  Score: {state['score']}")
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
        
        # Check if game is completed
        if state['state'] == 'completed':
            print("  Game Completed!")
            break
    
    # Reset and show final state
    game.reset()
    print(f"\nAfter reset: {game.get_state()}")


if __name__ == "__main__":
    main()