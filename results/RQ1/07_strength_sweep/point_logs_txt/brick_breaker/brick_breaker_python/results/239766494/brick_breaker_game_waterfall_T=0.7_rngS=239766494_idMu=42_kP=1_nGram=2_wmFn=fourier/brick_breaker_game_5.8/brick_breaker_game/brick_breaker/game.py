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
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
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
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False
        
    def _setup_bricks(self) -> None:
        """Set up the brick layout."""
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
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))
    
    def update(self) -> bool:
        """Update game state for one frame.
        
        Returns:
            bool: True if game should continue, False if game ended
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
        self.paddle.set_bounds(self.screen_width)
        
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
            if brick.destroyed:
                bricks_destroyed += 1
        
        # Check win condition
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.won = True
            return False
        
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            self.lost = True
            return False
        
        return True
    
    def render(self) -> None:
        """Render the current game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw game elements
        pygame.draw.rect(self.screen, self.ball.color, self.ball.rect)
        pygame.draw.rect(self.screen, self.paddle.color, self.paddle.rect)
        
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/loss message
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
            str: Result message indicating outcome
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
            return "Game interrupted"