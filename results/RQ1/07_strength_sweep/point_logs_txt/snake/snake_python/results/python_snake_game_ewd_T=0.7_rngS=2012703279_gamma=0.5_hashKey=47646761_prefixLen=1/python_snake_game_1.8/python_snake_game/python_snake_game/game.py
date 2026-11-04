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
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_size=grid_size, segment_size=segment_size)
        self.collision = Collision(grid_size=grid_size, segment_size=segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Process user input to control the snake's direction.
        
        Handles keyboard events to change the snake's movement direction.
        Prevents 180-degree turns and ensures smooth gameplay.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current game state
        snake_head = self.snake.head
        snake_segments = self.snake.get_segments()
        food_position = self.food.get_position()
        boundaries = (self.screen_width, self.screen_height)
        
        # Check for collisions
        collision_result = self.collision.check_collision(
            snake_head, food_position, snake_segments, boundaries
        )
        
        # Handle collisions
        if collision_result["wall_collision"] or collision_result["self_collision"]:
            self.game_over = True
            return
            
        # Check if food was eaten
        if collision_result["food_eaten"]:
            self.snake.grow()
            self.food.reset()
            self.score += 10
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, score, and game over message if applicable.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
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
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is over, handling input, updates, and rendering
        for each frame at the specified FPS rate.
        """
        running = True
        while running and not self.game_over:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(10)  # 10 FPS
            
        # Keep the game window open after game over
        while running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
            self.render()