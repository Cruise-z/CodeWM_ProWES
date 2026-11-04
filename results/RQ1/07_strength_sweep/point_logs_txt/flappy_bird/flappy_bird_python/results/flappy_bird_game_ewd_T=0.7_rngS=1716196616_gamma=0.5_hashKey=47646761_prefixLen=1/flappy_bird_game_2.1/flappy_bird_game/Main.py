"""
A minimal headless demonstration of the Flappy Bird game.
This file provides a runtime entrypoint that showcases the deterministic
game mechanics without GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic demo of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird demo...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate a few steps
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step+1}: {state}")
        
        # Simulate a flap action at step 3
        if step == 2:
            game.flap()
            print("  -> Bird flapped!")
    
    # Continue until game over
    while game.get_state()["state"] == "running":
        game.step()
        state = game.get_state()
        print(f"Step {step+1}: {state}")
        step += 1
    
    print("Game Over!")
    print(f"Final score: {game.get_state()['score']}")


if __name__ == "__main__":
    main()