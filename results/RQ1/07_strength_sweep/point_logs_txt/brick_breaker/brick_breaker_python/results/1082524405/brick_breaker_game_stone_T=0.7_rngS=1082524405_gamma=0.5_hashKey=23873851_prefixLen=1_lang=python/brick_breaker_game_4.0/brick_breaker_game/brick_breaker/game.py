"""Orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_bounce_direction
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """
    
    def __init__(self, width: int = 800, height: int = 600) -> None:
        """Initialize the game with default settings.
        
        Args:
            width: Screen width in pixels (default: 800)
            height: Screen height in pixels (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.width = width
        self.height = height
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.lives = 3
        
        # Initialize game objects
        self._initialize_game_objects()
    
    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with default positions and settings."""
        # Create the ball
        ball_x = self.width // 2
        ball_y = self.height // 2
        self.ball = Ball(ball_x, ball_y)
        self.ball.set_velocity(4.0, -4.0)  # Start moving diagonally
        
        # Create the paddle
        paddle_x = self.width // 2
        paddle_y = self.height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks (5 rows, 10 columns)
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        self.bricks = []
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(5):
            color = colors[row]
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
    
    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        paddle_speed = 5.0
        
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move(-paddle_speed)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move(paddle_speed)
    
    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        if not self.ball or not self.paddle:
            return
        
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            # Calculate bounce direction based on where the ball hits the paddle
            horizontal_bounce, vertical_bounce = calculate_bounce_direction(
                self.ball.get_rect(), 
                self.paddle.get_rect()
            )
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball.get_rect(), brick.get_rect()):
                brick.destroy()
                self.score.update()
                
                # Calculate bounce direction based on where the ball hits the brick
                horizontal_bounce, vertical_bounce = calculate_bounce_direction(
                    self.ball.get_rect(),
                    brick.get_rect()
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                break  # Only process the first collision per frame
        
        # Check if ball is below paddle (lose life)
        if self.ball.y - self.ball.radius > self.height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.width // 2
            self.ball.y = self.height // 2
            self.ball.set_velocity(4.0, -4.0)
        
        # Check win condition
        if self.score.is_winner(len(self.bricks)):
            self.running = False
    
    def _draw(self) -> None:
        """Draw all game objects to the screen."""
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    brick.get_rect()
                )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen, 
                self.paddle.color, 
                self.paddle.get_rect()
            )
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                self.ball.color,
                (int(self.ball.x), int(self.ball.y)),
                int(self.ball.radius)
            )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()
    
    def run(self) -> None:
        """Main game loop."""
        self.running = True
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Check lose condition
            if self.score and self.score.is_loser(self.lives):
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()