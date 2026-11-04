"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates all game elements.
    
    This class manages the game state, updates all entities, and handles
    the game loop logic including collisions, scoring, and win/loss conditions.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates game state, checks for collisions,
        and handles game events until the game ends.
        """
        # Game loop
        running = True
        while running:
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Check collision with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce(vertical=True)
            
            # Check collisions with bricks
            for brick in self.bricks:
                if check_brick_collision(self.ball, brick) and brick.alive:
                    brick.destroy()
                    self.score.update(10)
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
            
            # Check win condition
            destroyed_bricks = sum(1 for brick in self.bricks if not brick.alive)
            if self.score.is_win(len(self.bricks), destroyed_bricks):
                print("Congratulations! You won!")
                running = False
            
            # Check loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! You lost.")
                running = False

    def get_game_state(self) -> Tuple[Ball, Paddle, List[Brick], Score]:
        """
        Get the current state of all game entities.
        
        Returns:
            A tuple containing the ball, paddle, bricks, and score
        """
        return (self.ball, self.paddle, self.bricks, self.score)