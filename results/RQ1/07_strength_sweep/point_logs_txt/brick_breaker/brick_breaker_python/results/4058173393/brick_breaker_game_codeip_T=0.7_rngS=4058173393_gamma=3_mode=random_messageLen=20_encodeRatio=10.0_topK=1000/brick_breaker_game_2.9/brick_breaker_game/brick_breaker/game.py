"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen (default: 800).
            screen_height: Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game state
            self._update(direction)
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update(self, paddle_direction: int) -> None:
        """Update game state including ball movement and collision handling.

        Args:
            paddle_direction: Direction to move the paddle (-1, 0, or 1).
        """
        # Move paddle
        self.paddle.move(paddle_direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if check_brick_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.check_win(self.bricks):
            print("You win!")
            # In a real game, you might want to end the game here

    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game entities on the screen.

        Args:
            screen: Pygame surface to draw on.
        """
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))