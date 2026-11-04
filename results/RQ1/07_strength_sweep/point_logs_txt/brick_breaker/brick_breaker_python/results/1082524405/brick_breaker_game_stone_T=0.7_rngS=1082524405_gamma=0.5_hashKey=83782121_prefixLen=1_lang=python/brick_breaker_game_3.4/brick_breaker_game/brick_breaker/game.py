"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates all game entities,
and handles the overall game state management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            width (int): The width of the game window. Defaults to 800.
            height (int): The height of the game window. Defaults to 600.
        """
        # Initialize pygame
        pygame.init()
        
        # Game window settings
        self.width = width
        self.height = height
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(x=width // 2, y=height // 2)
        self.paddle = Paddle(x=width // 2 - 50, y=height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state flags
        self.running = False
        self.game_won = False
        self.game_lost = False

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        This method creates a grid of bricks at the top of the screen.
        """
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 + row * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and game state updates.
        """
        if not self.running:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(self.bricks)
                
        # Ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball boundaries
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom boundary - game over condition
        if self.ball.y + self.ball.radius >= self.height:
            self.game_lost = True
            self.running = False
            
        # Check win condition
        if self.score.is_game_won(len(self.bricks)):
            self.game_won = True
            self.running = False

    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method renders the ball, paddle, bricks, and score.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 255, 255),
                    pygame.Rect(brick.x, brick.y, brick.width, brick.height)
                )
                
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            pygame.Rect(self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over messages
        if self.game_won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.width//2, self.height//2))
            self.screen.blit(win_text, text_rect)
        elif self.game_lost:
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.width//2, self.height//2))
            self.screen.blit(lose_text, text_rect)
            
        # Update the display
        pygame.display.flip()

    def handle_events(self) -> None:
        """
        Handle input events from the user.
        
        This method processes keyboard input to control the paddle.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Get pressed keys for continuous movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.width:
            self.paddle.x = self.width - self.paddle.width

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating state,
        handling events, and rendering graphics.
        """
        self.running = True
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()