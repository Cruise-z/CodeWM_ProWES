"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import Optional, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_wall_collision,
    handle_paddle_collision,
    handle_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks = self._create_bricks()
        self.score = Score()
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False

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
        """Update the game state for one frame.
        
        Returns:
            True if the game should continue running, False if it should stop.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                return False
        
        # Handle paddle input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        if self.paddle.rect.left < 0:
            self.paddle.set_position(0)
        if self.paddle.rect.right > self.screen_width:
            self.paddle.set_position(self.screen_width - self.paddle.width)

        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        h_collision, v_collision = handle_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        # Handle wall bounces
        if h_collision:
            self.ball.bounce(horizontal=True)
        if v_collision:
            # Check if player lost
            if self.ball.rect.bottom >= self.screen_height:
                self.lost = True
                return False
            else:
                self.ball.bounce(vertical=True)
                
        # Check for paddle collision
        if handle_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Check for brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed:
                if handle_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.ball.bounce(vertical=True)
                    self.score.update(10)
                    
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check for win condition
        if len([b for b in self.bricks if not b.is_destroyed]) == 0:
            self.won = True
            return False
            
        return True

    def render(self) -> None:
        """Render the current game state to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw game elements
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (self.ball.rect.centerx, self.ball.rect.centery), 
            self.ball.radius
        )
        
        pygame.draw.rect(
            self.screen, 
            (255, 255, 255), 
            self.paddle.rect
        )
        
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
        
        # Draw win/lose messages
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(win_text, text_rect)
        elif self.lost:
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(lose_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            A string describing the result of the game.
        """
        while self.running:
            self.running = self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        if self.won:
            return "Congratulations! You won!"
        elif self.lost:
            return "Game Over! Better luck next time."
        else:
            return "Game stopped manually."