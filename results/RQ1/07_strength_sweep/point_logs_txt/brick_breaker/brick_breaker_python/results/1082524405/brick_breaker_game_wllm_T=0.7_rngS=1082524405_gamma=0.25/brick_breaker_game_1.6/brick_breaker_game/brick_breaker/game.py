"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the Game class which orchestrates the game's lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game lifecycle, including
        handling input, updating game state, and rendering.
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        while self.running and not self.game_over:
            # Process input (would normally be handled by pygame in a real implementation)
            # For testing purposes, we'll simulate simple movement
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check win/lose conditions
            self._check_game_end_conditions()
            
            # In a real game, this would be replaced with actual rendering
            # For now, we just simulate the loop
            
        # Game ended, determine win/lose
        if self.win:
            print("Congratulations! You won!")
        elif self.game_over:
            print("Game Over!")

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Ball-brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)

    def _check_game_end_conditions(self) -> None:
        """
        Check if the game has ended (win or lose).
        """
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if bricks_destroyed == len(self.bricks):
            self.win = True
            self.game_over = True
            
        # Check lose condition (ball goes below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True