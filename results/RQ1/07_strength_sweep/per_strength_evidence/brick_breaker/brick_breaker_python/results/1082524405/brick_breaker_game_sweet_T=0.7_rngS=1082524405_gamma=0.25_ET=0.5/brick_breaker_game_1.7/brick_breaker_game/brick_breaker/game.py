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
    the core game logic including collisions, scoring, and win/loss conditions.
    """

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(360, 550)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        for row in range(5):
            for col in range(10):
                x = 50 + col * 65
                y = 50 + row * 25
                self.bricks.append(Brick(x, y))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = True
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state, handles user input,
        checks for collisions, and renders the game until the game ends.
        """
        while self.running:
            # Handle events (in a real implementation, this would process pygame events)
            # For now, we'll simulate the game logic
            
            # Update ball position
            self.ball.move()
            
            # Check collisions with walls (horizontal)
            if self.ball.x <= self.ball.radius or self.ball.x >= 800 - self.ball.radius:
                self.ball.bounce(horizontal=True)
                
            # Check collisions with ceiling
            if self.ball.y <= self.ball.radius:
                self.ball.bounce(vertical=True)
                
            # Check collision with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce(vertical=True)
                
            # Check collisions with bricks
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if brick.alive and check_brick_collision(self.ball, brick):
                    self.ball.bounce(vertical=True)
                    brick.destroy()
                    self.score.update(10)
                    
            # Check if ball is out of bounds (bottom of screen)
            if self.ball.y > 600:
                self.running = False
                
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                
    def get_game_state(self) -> Tuple[Ball, Paddle, List[Brick], Score]:
        """
        Get the current state of the game entities.
        
        Returns:
            A tuple containing the ball, paddle, bricks, and score
        """
        return (self.ball, self.paddle, self.bricks, self.score)
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This method resets all game entities to their starting positions
        and clears the score.
        """
        # Reset ball position
        self.ball.set_position(400, 300)
        self.ball.dx = 5.0
        self.ball.dy = -5.0
        
        # Reset paddle position
        self.paddle.set_position(360, 550)
        
        # Reset bricks
        for brick in self.bricks:
            brick.alive = True
            
        # Reset score
        self.score.reset()
        
        # Reset game state
        self.running = True