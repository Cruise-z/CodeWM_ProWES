"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the Snake game by managing game components and flow.
    
    This class handles the main game loop, user input processing, game state updates,
    and rendering of the game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: Tuple[int, int] = (20, 15),
                 segment_size: int = 40) -> None:
        """
        Initialize the Game with screen dimensions and grid settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_size: Number of grid cells (width, height)
            segment_size: Size of each grid cell in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.segment_size = segment_size
        
        # Game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_size=grid_size, segment_size=segment_size)
        self.collision = Collision(grid_size=grid_size, segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        self.running = True
        self.game_over = False
        self.score = 0
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    if self.game_over and event.key == pygame.K_SPACE:
                        self.reset_game()
                    elif not self.game_over:
                        self.handle_keydown(event.key)
            
            if not self.game_over:
                # Update game state
                self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)
        
        return "game_over"
    
    def handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in directions:
            self.snake.change_direction(directions[key])
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Get current game state
        snake_head = self.snake.head
        snake_segments = self.snake.get_segments()
        food_position = self.food.get_position()
        boundaries = (self.screen_width, self.screen_height)
        
        # Check for collisions
        collision_results = self.collision.check_collision(
            snake_head, food_position, snake_segments, boundaries
        )
        
        # Handle collisions
        if collision_results["wall_collision"] or collision_results["self_collision"]:
            self.game_over = True
            return
        
        # Check if food was eaten
        if collision_results["food_eaten"]:
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear the screen
        self.screen.fill((0, 0, 0))  # Black background
        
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
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.reset()
        self.game_over = False
        self.score = 0