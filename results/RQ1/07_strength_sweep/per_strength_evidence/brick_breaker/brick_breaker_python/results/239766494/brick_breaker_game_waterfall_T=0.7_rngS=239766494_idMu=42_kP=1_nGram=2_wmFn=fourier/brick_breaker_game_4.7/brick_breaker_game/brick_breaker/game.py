"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size and entities.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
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
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))
    
    def update(self) -> bool:
        """Update the game state for one frame.
        
        Returns:
            bool: True if the game should continue, False if game over
        """
        # Handle paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Ensure paddle stays within screen bounds
        self.paddle.set_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(10)
                bricks_destroyed += 1
                
        # Check win condition
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return False
            
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            return False
            
        return True
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result message of the game run.
        """
        pygame.init()
        
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Update game state
            running = self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.rect(screen, self.ball.color, self.ball.rect)
            
            # Draw paddle
            pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()
        
        # Return appropriate message based on game outcome
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return "You Win!"
        else:
            return "Game Over"