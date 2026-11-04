"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_bounce_direction
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, manages all game entities,
    processes user input, and updates game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Setup screen
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        self.running = True
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def handle_events(self) -> None:
        """Process user input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle based on input (simplified for this implementation)
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move("left", self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move("right", self.screen_width)
        
        # Check for collisions
        self._handle_ball_paddle_collision()
        self._handle_ball_brick_collisions()
        
        # Check if ball is out of bounds (simplified lose condition)
        if self.ball.rect.top > self.screen_height:
            # In a full implementation, this would trigger a game over
            pass
        
        # Update score
        self.score.update(self.bricks)

    def _handle_ball_paddle_collision(self) -> None:
        """Handle collision between ball and paddle."""
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = calculate_bounce_direction(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_direction)

    def _handle_ball_brick_collisions(self) -> None:
        """Handle collisions between ball and bricks."""
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                bounce_direction = calculate_bounce_direction(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_direction)
                break  # Only handle one collision per frame for simplicity

    def draw(self) -> None:
        """Draw all game elements to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, processing events,
        updating game state, and rendering the display.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()