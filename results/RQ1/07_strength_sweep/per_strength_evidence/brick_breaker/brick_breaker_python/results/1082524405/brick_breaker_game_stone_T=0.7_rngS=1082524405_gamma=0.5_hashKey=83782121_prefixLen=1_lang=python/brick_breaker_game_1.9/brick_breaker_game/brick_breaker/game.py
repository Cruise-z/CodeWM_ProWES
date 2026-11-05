"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the main game loop, entity updates,
and game state management.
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
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates all game entities,
    handles collisions, and tracks the game state.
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
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Initialize bricks
        self.bricks: List[Brick] = []
        self._initialize_bricks()
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game loop control
        self.running = False
        self.clock = pygame.time.Clock()

    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the screen
        until the game is exited.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self.update()
            
            # Render the screen
            self.draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def update(self) -> None:
        """
        Update all game entities and handle game logic.
        
        This method moves the ball, checks for collisions,
        updates the score, and handles win/loss conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For now, we'll just move it left and right for demo purposes
        self.paddle.move("left")
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check for collisions with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce("horizontal")
        if self.ball.rect.top <= 0:
            self.ball.bounce("vertical")
        
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.increment_bricks_destroyed()
                self.score.update()
                break  # Only process one collision per frame
        
        # Check if ball is lost (falls below screen)
        if self.ball.rect.top > self.screen_height:
            self.score.lose_life()
            if not self.score.is_loss():
                # Reset ball position
                self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
        
        # Check win condition
        if self.score.is_win():
            print("Congratulations! You won!")
            self.running = False

    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen, draws all entities, and updates the display.
        """
        # Fill the screen with black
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()