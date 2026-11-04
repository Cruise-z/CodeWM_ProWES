"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes components, and runs
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game clock
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = self._create_bricks()
        self.score = Score()
        
    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks at the top of the screen.
        
        Returns:
            A list of Brick objects arranged in rows
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start positions for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        return bricks
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        checks for collisions, and renders the game.
        """
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check for wall collisions
            self._handle_wall_collisions()
            
            # Check for collisions with paddle
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Check for collisions with bricks
            for brick in self.bricks:
                if check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                print("Congratulations! You won!")
                running = False
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()
    
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        This method reverses ball direction when it hits the sides or top of the screen.
        """
        # Left and right wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        
        # Bottom wall collision (loss condition)
        if self.ball.rect.bottom >= self.screen_height:
            print("Game Over! Ball fell below paddle.")
            pygame.quit()
    
    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        
        This method clears the screen and redraws all game objects.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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