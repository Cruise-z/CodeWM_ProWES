"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, handles user input, updates
    game state, and renders the game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.snake = None
        self.food = None
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Game constants
        self.segment_size = 20
        self.grid_size = (screen_width, screen_height)
        
    def _initialize_pygame(self) -> None:
        """Initialize Pygame and create the game window."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def _setup_game_objects(self) -> None:
        """Set up the initial game objects (snake and food)."""
        # Initialize snake at center of screen
        initial_snake_pos = (self.screen_width // 2, self.screen_height // 2)
        self.snake = Snake(initial_snake_pos, self.segment_size)
        
        # Initialize food
        self.food = Food(self.grid_size, self.segment_size)
        
        # Ensure food doesn't spawn on snake
        while self.food.get_position() in self.snake.get_segments():
            self.food.generate_food()
            
        self.score = 0
        self.game_over = False
        
    def _handle_input(self) -> None:
        """Handle keyboard input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed key
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
                
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision detection."""
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
            # Ensure new food doesn't spawn on snake
            while self.food.get_position() in self.snake.get_segments():
                self.food.generate_food()
                
        # Check for wall collision
        if Collision.check_wall_collision(self.snake, self.grid_size):
            self.game_over = True
            return
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.game_over = True
            
    def _draw_game_elements(self) -> None:
        """Draw all visible game elements on the screen."""
        if not self.screen:
            return
            
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        self._initialize_pygame()
        self._setup_game_objects()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                    
                # Handle key press for restart after game over
                if event.type == pygame.KEYDOWN and self.game_over:
                    if event.key == pygame.K_SPACE:
                        self._setup_game_objects()
                        
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        pygame.quit()
        return "game_over"