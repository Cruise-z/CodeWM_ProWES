"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import Optional, Tuple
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
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game entities
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks = self._create_bricks()
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> list:
        """Create a grid of bricks.
        
        Returns:
            List of Brick objects arranged in a grid.
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                bricks.append(Brick(x, y, brick_width, brick_height))
                
        return bricks

    def update(self) -> bool:
        """Update game state for one frame.
        
        Returns:
            True if the game should continue, False if game over.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                return False
        
        # Move paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle within screen bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Move ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball fell below screen
        if self.ball.rect.bottom >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
                return False
            # Reset ball position
            self.ball = Ball()
        
        # Check paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, 
            self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Check brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.is_destroyed:
                continue
                
            horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                self.ball.rect, 
                brick.rect
            )
            
            if horizontal_bounce or vertical_bounce:
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Check win condition
                bricks_destroyed = sum(1 for b in self.bricks if b.is_destroyed)
                if self.score.is_winner(bricks_destroyed, len(self.bricks)):
                    self.running = False
                    return False
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        return True

    def render(self) -> None:
        """Render the current game state."""
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (self.ball.rect.centerx, self.ball.rect.centery), 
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
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen, 
                    (255, 0, 0), 
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        pygame.display.flip()  # Update the display

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            String describing the game outcome.
        """
        while self.running:
            self.update()
            self.render()
            self.clock.tick(60)  # Cap at 60 FPS
            
        # Return game outcome
        if self.lives <= 0:
            return "Game Over - You lose!"
        elif self.score.is_winner(
            sum(1 for b in self.bricks if b.is_destroyed), 
            len(self.bricks)
        ):
            return "Congratulations! You win!"
        else:
            return "Game interrupted"