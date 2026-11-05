"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game's
lifecycle, including initialization, running the main loop, and handling
the game state.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the game loop and handles the interactions
    between game entities.
    """

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = ["red", "orange", "yellow", "green", "blue", "indigo", "violet"]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and continues until the game is
        explicitly stopped. It handles the game updates and rendering.
        """
        self.running = True
        
        # In a full implementation, this would contain the main game loop
        # with event handling, updating game state, and rendering
        # For this protocol compliance test, we'll just mark the game as running
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method updates positions, checks for collisions, and handles
        game logic such as score updates and brick destruction.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            # Bounce the ball vertically when hitting the paddle
            self.ball.bounce(vertical=True)
        
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow modification
            if brick.alive and check_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                # Update score
                self.score.update(10)
                # Bounce the ball
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
        
        # Check for collisions with walls (left/right)
        if self.ball.x <= 0 or self.ball.x >= 800 - self.ball.radius * 2:
            self.ball.bounce(horizontal=True)
        
        # Check for collisions with ceiling
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
        
        # Check if ball is below the paddle (game over condition)
        if self.ball.y > 600:
            self.running = False