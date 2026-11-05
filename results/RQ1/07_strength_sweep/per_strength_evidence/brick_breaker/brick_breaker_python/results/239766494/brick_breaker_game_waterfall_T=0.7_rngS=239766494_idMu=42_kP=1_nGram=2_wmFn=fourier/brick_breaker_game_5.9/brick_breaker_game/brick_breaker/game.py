"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_wall_collision,
    handle_paddle_collision,
    handle_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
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
        """Create and position the bricks for the level."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                if row % 2 == 0:
                    color = (255, 0, 0)  # Red
                else:
                    color = (0, 255, 0)  # Green
                    
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))
    
    def update(self) -> bool:
        """Update the game state for one frame.
        
        Returns:
            True if the game should continue, False if game over
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check paddle collision
        handle_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_brick_collision(self.ball, brick):
                self.score.update(10)
                bricks_destroyed += 1
        
        # Check win condition
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return False  # Win condition met
            
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            return False  # Loss condition met
            
        return True  # Continue game
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Result message indicating win or loss
        """
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Ensure paddle stays within bounds
            self.paddle.set_bounds(self.screen_width)
            
            # Update game state
            running = self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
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
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
            
        pygame.quit()
        
        # Return appropriate message
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return "You Win!"
        else:
            return "Game Over"