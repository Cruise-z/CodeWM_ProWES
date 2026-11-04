"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.lives = 3
        self.running = True
        self.won = False
        self.lost = False

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def update(self) -> bool:
        """Update game state for one frame.
        
        Returns:
            True if the game should continue, False if game over.
        """
        if self.lost or self.won:
            return False
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle
        self.paddle.move(0)  # No input, just for bounds checking
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Handle ball-paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Handle ball-brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed:
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, brick.rect
                )
                if horizontal_bounce or vertical_bounce:
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                    brick.destroy()
                    self.score.update(10)
                    bricks_to_remove.append(brick)
                    break  # Only one collision per frame
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if ball went below paddle (lose life)
        if self.ball.rect.top > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.lost = True
            else:
                # Reset ball position
                self.ball = Ball()
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.is_destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.won = True
            
        return True

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Result message of the game.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        while self.running and not self.lost and not self.won:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle input (for demonstration, using constant movement)
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Update game state
            self.running = self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(screen, (255, 0, 0), brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()
        
        if self.won:
            return "Congratulations! You won!"
        elif self.lost:
            return "Game Over! Better luck next time."
        else:
            return "Game exited normally."