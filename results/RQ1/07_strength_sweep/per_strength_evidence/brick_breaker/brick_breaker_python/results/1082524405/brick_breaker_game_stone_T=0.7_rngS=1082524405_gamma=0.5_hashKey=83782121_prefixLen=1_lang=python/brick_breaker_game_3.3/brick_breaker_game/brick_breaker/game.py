"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game objects, handles
    collisions, and determines win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game window. Defaults to 800.
            screen_height (int): Height of the game window. Defaults to 600.
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height - 100)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        # Clear existing bricks
        self.bricks.clear()
        
        # Create new bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Assign different point values based on row
                points = (row + 1) * 10
                
                brick = Brick(x, y, brick_width, brick_height, points)
                self.bricks.append(brick)
        
        # Set total bricks for scoring
        self.score.set_total_bricks(len(self.bricks))

    def handle_events(self) -> None:
        """
        Handle pygame events such as quitting and keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """
        Update game state including ball movement, collision detection,
        and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Handle paddle movement (simple AI for demo purposes)
        # In a full implementation, this would respond to player input
        self.paddle.move(1)  # Move right
        
        # Clamp paddle to screen bounds
        self.paddle.clamp_to_bounds(0, self.screen_width)
        
        # Check collisions with walls
        self._handle_wall_collisions()
        
        # Check collisions with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check collisions with bricks
        self._handle_brick_collisions()
        
        # Check if ball is out of bounds (loss condition)
        if self.ball.y > self.screen_height:
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        """
        # Check each brick for collision
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                self.score.increment_bricks_destroyed()
                self.score.update(brick.get_points())
                
                # Bounce the ball
                self.ball.bounce(vertical=True)
                
                # Check win condition
                if self.score.is_win():
                    self.running = False
                break

    def draw(self) -> None:
        """
        Draw all game objects to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()