"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the movement of
the ball, paddle, bricks, and score management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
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
        
        # Set up game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Create initial bricks
        self._create_bricks()
    
    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        self.bricks.clear()
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, processing events,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game objects
            self._update(direction)
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        pygame.quit()
    
    def _update(self, paddle_direction: int) -> None:
        """
        Update the game state.
        
        Args:
            paddle_direction (int): Direction for paddle movement (-1, 0, or 1)
        """
        # Move the paddle
        self.paddle.move(paddle_direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        self._handle_wall_collisions()
        
        # Check paddle collision
        self._handle_paddle_collision()
        
        # Check brick collisions
        self._handle_brick_collisions()
        
        # Check if ball is out of bounds
        if self.ball.y > self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
    
    def _handle_wall_collisions(self) -> None:
        """Handle collisions with the walls of the game area."""
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
    
    def _handle_paddle_collision(self) -> None:
        """Handle collision between the ball and the paddle."""
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, self.paddle.rect
            )
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
    
    def _handle_brick_collisions(self) -> None:
        """Handle collisions between the ball and bricks."""
        bricks_to_remove = []
        
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            if check_collision(self.ball.rect, brick.rect):
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, brick.rect
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(brick.points)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
    
    def _render(self) -> None:
        """Render all game elements to the screen."""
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
            if not brick.destroyed:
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