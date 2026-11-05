"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and collision handling to create a complete gameplay experience.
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
    
    This class manages the game state, updates all entities, handles
    collisions, and controls the main game loop.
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
        
        # Store screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 8
        rows = 10
        
        # Calculate starting position to center the brick wall
        total_width = bricks_per_row * (brick_width + brick_padding) - brick_padding
        start_x = (screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(bricks_per_row):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color_index = row % len(colors)
                
                self.bricks.append(Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[color_index]
                ))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        checks for collisions, and renders the game.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame when done
        pygame.quit()

    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This method updates the ball's position, handles collisions
        with walls, paddle, and bricks, and updates the score.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only process one collision per frame for simplicity
                
        # Check win condition
        if self.score.is_win():
            print("Congratulations! You won!")
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        This method reverses the ball's direction when it hits
        the left, right, or top walls.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall collision (loss condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            print("Game Over! Ball fell below paddle.")
            self.running = False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all game entities
        including bricks, paddle, ball, and score.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw bricks remaining
        bricks_text = font.render(f"Bricks: {self.score.bricks_destroyed}/{self.score._max_bricks}", 
                                 True, (255, 255, 255))
        self.screen.blit(bricks_text, (10, 50))
        
        # Update display
        pygame.display.flip()