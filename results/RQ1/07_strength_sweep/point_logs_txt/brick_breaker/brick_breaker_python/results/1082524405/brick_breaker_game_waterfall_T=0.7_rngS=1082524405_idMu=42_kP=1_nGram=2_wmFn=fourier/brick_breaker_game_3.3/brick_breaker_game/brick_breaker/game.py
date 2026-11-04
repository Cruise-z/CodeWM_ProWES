"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop and coordinates all game entities
including the ball, paddle, bricks, and score tracking.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width - self.paddle.width)
    
    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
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
                
                brick = Brick(x, y, brick_width, brick_height, color, 10)
                self.bricks.append(brick)
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game state updates,
        and rendering until the game is exited.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()
    
    def _update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collisions(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        if horizontal_bounce:
            self.ball.bounce(horizontal=True)
        if vertical_bounce:
            # Check if player lost
            if self.score.is_loss(self.ball.y, self.screen_height):
                self.running = False
            else:
                self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Handle brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.score.update(brick.points)
                    self.ball.bounce(horizontal=True, vertical=True)
                    bricks_to_remove.append(brick)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if self.score.is_win(
            len([b for b in self.bricks if b.is_destroyed()]),
            len(self.bricks)
        ):
            self.running = False
    
    def _render(self) -> None:
        """Render the current game state."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()