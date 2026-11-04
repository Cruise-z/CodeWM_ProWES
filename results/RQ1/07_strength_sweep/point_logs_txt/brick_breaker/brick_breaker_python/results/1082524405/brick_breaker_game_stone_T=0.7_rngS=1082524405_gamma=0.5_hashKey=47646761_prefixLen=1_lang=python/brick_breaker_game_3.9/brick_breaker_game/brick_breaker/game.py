"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, manages all game entities,
    processes input events, and updates the game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup screen
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks for the current level.
        """
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        padding = 5
        offset_x = (self.screen_width - (brick_cols * (brick_width + padding))) // 2
        offset_y = 50
        
        # Create bricks
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = offset_x + col * (brick_width + padding) + brick_width // 2
                y = offset_y + row * (brick_height + padding) + brick_height // 2
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
        
        # Set total bricks for score tracking
        self.score.set_total_bricks(len(self.bricks))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game画面 until the game ends.
        """
        self.running = True
        
        while self.running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Keep paddle within bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            self._handle_wall_collisions()
            
            # Check paddle collision
            if check_collision(self.ball.rect, self.paddle.rect):
                # Calculate new ball speed based on where it hit the paddle
                new_speed_x, new_speed_y = handle_ball_collision(
                    self.ball.rect, self.paddle.rect, self.ball.speed_x, self.ball.speed_y
                )
                self.ball.speed_x = new_speed_x
                self.ball.speed_y = new_speed_y
            
            # Check brick collisions
            self._handle_brick_collisions()
            
            # Check if ball is out of bounds (lose condition)
            if self.ball.rect.top > self.screen_height:
                # Reset ball position
                self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
                # Reset paddle position
                self.paddle = Paddle(self.screen_width // 2, self.screen_height - 50)
            
            # Check win condition
            if self.score.is_win():
                # Reset game for next level or end
                self._initialize_bricks()
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        """
        # Left and right walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        """
        # Check each brick for collision
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                # Mark brick as destroyed
                brick.destroy()
                
                # Update score
                self.score.update()
                
                # Calculate new ball speed based on where it hit the brick
                new_speed_x, new_speed_y = handle_ball_collision(
                    self.ball.rect, brick.rect, self.ball.speed_x, self.ball.speed_y
                )
                self.ball.speed_x = new_speed_x
                self.ball.speed_y = new_speed_y
                break  # Only handle first collision per frame

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()