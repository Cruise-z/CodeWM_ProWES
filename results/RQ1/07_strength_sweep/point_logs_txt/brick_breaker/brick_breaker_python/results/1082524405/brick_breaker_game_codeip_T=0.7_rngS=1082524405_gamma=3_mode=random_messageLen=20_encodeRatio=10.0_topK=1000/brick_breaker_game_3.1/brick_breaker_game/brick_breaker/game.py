"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collisions
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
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
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.lives = 3
        
        # Initialize game entities
        self._initialize_game_entities()
    
    def _initialize_game_entities(self) -> None:
        """Initialize all game entities."""
        # Create the ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create the paddle
        paddle_width = 100
        paddle_height = 15
        self.paddle = Paddle(
            x=(self.screen_width - paddle_width) // 2,
            y=self.screen_height - 30,
            width=paddle_width,
            height=paddle_height
        )
        
        # Create bricks
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = (self.screen_width - brick_padding) // (brick_width + brick_padding)
        brick_rows = 5
        
        self.bricks = []
        for row in range(brick_rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=(255, 0, 0),
                    points=10
                )
                self.bricks.append(brick)
        
        # Create score tracker
        self.score = Score()
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game has finished.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Get pressed keys for continuous movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                direction = -1
            elif keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                direction = 1
            
            # Move the paddle
            if self.paddle:
                self.paddle.move(direction)
            
            # Move the ball
            if self.ball:
                self.ball.move()
            
            # Handle collisions
            if self.ball and self.paddle:
                if check_collision(self.ball, self.paddle):
                    handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Check brick collisions
            if self.ball:
                for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
                    if not brick.is_destroyed() and check_collision(self.ball, brick):
                        destroyed = handle_ball_brick_collision(self.ball, brick)
                        if destroyed:
                            self.score.update(bricks_destroyed=1, points=brick.points)
            
            # Handle wall collisions
            if self.ball:
                handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            
            # Check for game over conditions
            if self.ball and self.ball.rect.bottom >= self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.x = self.screen_width // 2
                    self.ball.y = self.screen_height // 2
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
            
            # Check for win condition
            if self.score and self.score.is_win(len(self.bricks)):
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()
        return "Game finished"
    
    def _draw(self) -> None:
        """Draw all game elements on the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        if self.paddle:
            pygame.draw.rect(self.screen, self.paddle.color, self.paddle.rect)
        
        # Draw the ball
        if self.ball:
            pygame.draw.circle(self.screen, self.ball.color, 
                             (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        if self.score:
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()