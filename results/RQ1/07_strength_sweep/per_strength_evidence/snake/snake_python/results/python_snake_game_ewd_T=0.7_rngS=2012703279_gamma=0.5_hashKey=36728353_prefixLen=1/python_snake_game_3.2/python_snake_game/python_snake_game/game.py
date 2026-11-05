"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and orchestrates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            segment_size: Size of each snake and food segment in pixels
        """
        self.window_width = window_width
        self.window_height = window_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(segment_size=segment_size)
        self.bounds = (window_width, window_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))

    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move(self.bounds)
        
        # Check for food collision
        if Collision.check_food_collision(
                self.snake.head, 
                self.food.position, 
                self.segment_size):
            self.snake.grow()
            self.food.consume()
            self.score += 10
            
        # Generate new food if needed
        if self.food.is_eaten():
            self.food.generate_food(self.bounds, self.snake.segments)
            
        # Check for self collision
        if Collision.check_self_collision(self.snake.segments):
            self.game_over = True
            
        # Check for boundary collision
        if Collision.check_boundary_collision(
                self.snake.head, 
                self.bounds, 
                self.segment_size):
            self.game_over = True

    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        pygame.draw.rect(
            self.screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self.food.position[0], self.food.position[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_text = self.font.render("Game Over! Press R to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.window_width//2, self.window_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_r and self.game_over:
                        # Restart game
                        self.restart_game()
                    elif event.key == pygame.K_ESCAPE:
                        running = False
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS

    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False