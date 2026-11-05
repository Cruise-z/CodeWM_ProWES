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
from .collision import check_collision, calculate_bounce_direction
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, initializes game objects,
    processes user input, updates game state, and manages win/lose conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game instance with default screen dimensions.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        self.running = False
        
        # Initialize Pygame
        pygame.init()
        
    def _initialize_game_objects(self) -> None:
        """
        Initialize all game objects including ball, paddle, bricks, and score.
        """
        # Create the ball at the center of the screen
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create the paddle at the bottom center
        paddle_x = (self.screen_width - 80) // 2
        paddle_y = self.screen_height - 30
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks in a grid pattern
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 10
        bricks_rows = 5
        
        # Calculate starting x and y position to center the bricks
        total_width = bricks_per_row * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks with different colors
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(bricks_rows):
            for col in range(bricks_per_row):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
    def _handle_input(self) -> None:
        """
        Process user input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move("left", self.screen_width)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move("right", self.screen_width)
            
    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Wall collisions (left/right/top)
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce("horizontal")
        if self.ball.rect.top <= 0:
            self.ball.bounce("vertical")
            
        # Paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = calculate_bounce_direction(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_direction)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                bounce_direction = calculate_bounce_direction(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_direction)
                break  # Only handle one collision per frame
                
        # Update score
        self.score.update(self.bricks)
        
        # Ball falls below paddle (simple lose condition)
        if self.ball.rect.top > self.screen_height:
            # In a real implementation, this would trigger a game over
            pass
            
    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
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
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game window, sets up game objects,
        and runs the continuous game loop until the game ends.
        """
        # Initialize game objects
        self._initialize_game_objects()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Cap the frame rate
            self.clock.tick(60)
            
            # Check for win condition
            if self.score.is_win():
                # Display win message
                font = pygame.font.Font(None, 72)
                win_text = font.render("YOU WIN!", True, (0, 255, 0))
                text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                self.screen.blit(win_text, text_rect)
                pygame.display.flip()
                pygame.time.wait(3000)  # Show win message for 3 seconds
                self.running = False
                
        # Clean up
        pygame.quit()