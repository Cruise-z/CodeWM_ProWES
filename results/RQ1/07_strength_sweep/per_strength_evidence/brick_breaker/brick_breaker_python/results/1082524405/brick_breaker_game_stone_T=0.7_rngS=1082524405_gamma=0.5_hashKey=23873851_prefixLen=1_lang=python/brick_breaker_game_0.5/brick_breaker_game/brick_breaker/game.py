"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, object interactions, and state transitions
    for the complete Brick Breaker experience.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = brick_padding
        brick_start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Score management
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.ball_lost = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's lifecycle, including event processing,
        updating game objects, and rendering the screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game objects
            if not self.ball_lost:
                self.ball.move()
                self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check game over conditions
            if self.ball.y > self.screen_height:
                self.ball_lost = True
            
            if self.score.is_game_won() or self.ball_lost:
                self.running = False
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_collisions(self) -> None:
        """
        Handle all collision detection and responses.
        
        This method checks for collisions between the ball and various game objects,
        updating their states accordingly.
        """
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            # Add some angle based on where the ball hits the paddle
            paddle_center = self.paddle.x
            ball_center = self.ball.x
            offset = (ball_center - paddle_center) / (self.paddle.width / 2)
            self.ball.speed_x = offset * 5  # Adjust horizontal speed based on hit position
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame for simplicity

    def _render(self) -> None:
        """
        Render all game objects to the screen.
        
        This method clears the screen and draws all visible game elements.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()