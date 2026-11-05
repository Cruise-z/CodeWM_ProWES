"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes entities, runs the main loop,
    and handles the coordination between ball, paddle, bricks, and scoring.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Store screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score(initial_lives=3)
        self.score._total_bricks = len(self.bricks)
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Colors
        self.bg_color = (0, 0, 0)
        self.ball_color = (255, 255, 255)
        self.paddle_color = (255, 255, 255)
        self.brick_colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
            (75, 0, 130),  # Indigo
            (238, 130, 238), # Violet
            (255, 192, 203)  # Pink
        ]

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game entities, checks for collisions, and renders the screen
        until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                direction = -1
            elif keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                direction = 1
                
            # Move the paddle
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Handle brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    break  # Only process one collision per frame
            
            # Update score
            self.score.update(self.bricks)
            
            # Check for game over conditions
            if self.ball.rect.top > self.screen_height:
                self.score.lose_life()
                if not self.score.is_game_over():
                    # Reset ball position
                    self.ball.rect.x = self.screen_width // 2 - self.ball.radius
                    self.ball.rect.y = self.screen_height // 2 - self.ball.radius
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
                else:
                    self.running = False
            
            # Check for win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        This method checks if the ball hits the left/right/top/bottom
        boundaries and reverses its direction accordingly.
        """
        # Left and right walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall - this will trigger game over in main loop

    def _render(self) -> None:
        """
        Render all game entities to the screen.
        
        This method clears the screen and draws the ball, paddle, and bricks
        in their current positions.
        """
        # Clear screen
        self.screen.fill(self.bg_color)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball_color,
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle_color,
            self.paddle.rect
        )
        
        # Draw bricks
        for i, brick in enumerate(self.bricks):
            if not brick.is_destroyed():
                color_index = i % len(self.brick_colors)
                pygame.draw.rect(
                    self.screen,
                    self.brick_colors[color_index],
                    brick.rect
                )
        
        # Draw score and lives
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()