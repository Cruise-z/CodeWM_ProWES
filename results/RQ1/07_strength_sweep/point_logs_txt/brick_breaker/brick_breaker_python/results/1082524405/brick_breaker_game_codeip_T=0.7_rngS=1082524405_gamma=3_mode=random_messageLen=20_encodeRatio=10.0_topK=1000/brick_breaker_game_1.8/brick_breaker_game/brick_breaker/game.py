"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game objects.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game entities,
    and handles the core game logic including movement, collisions,
    and scoring.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(5):
            for col in range(10):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        self.running = True
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check for collisions with walls
            self._handle_wall_collisions()
            
            # Check for collisions with paddle
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
                
            # Check for collisions with bricks
            for brick in self.bricks:
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    
            # Update score
            self.score.update(self.bricks)
            
            # Check game end conditions
            if self.score.is_game_won(self.bricks):
                print(f"Congratulations! You won with a score of {self.score.get_score()}!")
                self.running = False
            elif self.ball.is_off_screen(self.screen_height):
                print(f"Game Over! Your final score was {self.score.get_score()}")
                self.running = False
                
            # Draw everything
            self._draw()
            
            # Control frame rate
            clock.tick(60)
            
        # Clean up
        pygame.quit()
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle ball collisions with screen walls.
        
        This method checks if the ball hits the left, right, or top walls
        and reverses its direction accordingly.
        """
        # Left wall collision
        if self.ball.rect.left <= 0:
            self.ball.bounce('horizontal')
            self.ball.rect.left = 0
            
        # Right wall collision
        if self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.rect.right = self.screen_width
            
        # Top wall collision
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            self.ball.rect.top = 0
            
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and redraws all game objects
        including the ball, paddle, bricks, and score display.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.get_color(),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()