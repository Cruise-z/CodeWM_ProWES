"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game's
lifecycle, including initialization, running the main loop, and managing
the game entities.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the game loop and handles the interactions
    between game entities.
    """

    def __init__(self) -> None:
        """
        Initialize the game with default entities and state.
        
        Sets up the ball, paddle, bricks, and score with default values.
        """
        # Initialize game entities
        self.ball: Ball = Ball(400, 300, 5, 5)
        self.paddle: Paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method contains the core game loop that updates the game state
        and handles user input. It continues running until the game ends.
        """
        # Game loop would typically run here
        # For this implementation, we'll just simulate a basic execution
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method updates positions, checks for collisions, and handles
        game logic such as brick destruction and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            # Bounce the ball vertically when hitting the paddle
            self.ball.bounce(vertical=True)
        
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow modification
            if brick.active and check_collision(self.ball, brick):
                # Destroy the brick and bounce the ball
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)  # Add points for destroying a brick
                
                # Break out of the loop since only one collision per frame is handled
                break
        
        # Check if ball is out of bounds (bottom of screen)
        # This is a simple boundary check - in a real game, you might want more sophisticated logic
        if self.ball.y > 600:  # Assuming screen height is 600
            # Reset ball position for simplicity
            self.ball.x = 400
            self.ball.y = 300
            self.ball.dx = 5
            self.ball.dy = 5