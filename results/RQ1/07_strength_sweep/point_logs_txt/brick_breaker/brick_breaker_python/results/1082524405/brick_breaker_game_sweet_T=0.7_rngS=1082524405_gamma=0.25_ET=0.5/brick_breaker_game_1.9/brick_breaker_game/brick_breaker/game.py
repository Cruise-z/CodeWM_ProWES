"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision detection
and scoring.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the core game logic including collisions and scoring.
    """

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(360, 550)
        
        # Create bricks - 5 rows of 10 bricks
        self.bricks: List[Brick] = []
        for row in range(5):
            for col in range(10):
                x = 50 + col * 65
                y = 50 + row * 25
                self.bricks.append(Brick(x, y))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, updating entities
        and checking game conditions until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game state
            self._update()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                
            # Check lose condition (ball falls below paddle)
            if self.ball.y > 600:
                self.running = False
                
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This private method handles the core game logic including:
        - Moving the ball
        - Checking collisions
        - Updating score
        - Handling brick destruction
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            # Bounce the ball vertically when hitting the paddle
            self.ball.bounce(vertical=True)
            
        # Check collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.alive and check_brick_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                
                # Update score
                self.score.update(10)
                
                # Bounce the ball
                self.ball.bounce(vertical=True)
                
                # Break out of loop since only one brick can be hit per frame
                break
                
        # Handle wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= 800:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current positions and states
            of game entities.
        """
        return {
            "ball": self.ball.get_position(),
            "paddle": self.paddle.get_position(),
            "bricks": [brick.get_position() for brick in self.bricks if brick.alive],
            "score": self.score.value
        }