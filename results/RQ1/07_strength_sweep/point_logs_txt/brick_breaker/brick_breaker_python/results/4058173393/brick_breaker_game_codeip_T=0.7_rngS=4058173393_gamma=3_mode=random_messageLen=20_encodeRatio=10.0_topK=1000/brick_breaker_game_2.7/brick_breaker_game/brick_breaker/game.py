"""Game lifecycle orchestration for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    check_brick_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game state
            self._update(direction)
            
            # Render everything
            screen.fill((0, 0, 0))
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()

    def _update(self, paddle_direction: int) -> None:
        """Update game state including positions and collisions."""
        # Move paddle
        self.paddle.move(paddle_direction)
        
        # Keep paddle within screen bounds
        if self.paddle.rect.left < 0:
            self.paddle.rect.left = 0
        if self.paddle.rect.right > self.screen_width:
            self.paddle.rect.right = self.screen_width
        
        # Move ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collisions with bricks
        for brick in self.bricks:
            if check_brick_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle first collision per frame
        
        # Update score
        self.score.update(self.bricks)

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game entities to the screen."""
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
            if not brick.is_destroyed():
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))