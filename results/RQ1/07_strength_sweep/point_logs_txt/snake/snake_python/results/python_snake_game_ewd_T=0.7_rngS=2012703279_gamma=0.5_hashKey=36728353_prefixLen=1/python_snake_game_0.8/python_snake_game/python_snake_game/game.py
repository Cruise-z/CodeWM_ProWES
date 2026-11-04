"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game state, user input, and coordination between
    the snake, food, and collision detection systems.
    """

    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_length: int = 3) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels.
            screen_height: Height of the game window in pixels.
            segment_size: Size of each snake and food segment in pixels.
            initial_snake_length: Initial length of the snake in segments.
        """
        # Game window dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Create game entities
        initial_snake_pos = (self.grid_width // 2 * segment_size, 
                           self.grid_height // 2 * segment_size)
        self.snake = Snake(initial_snake_pos, segment_size)
        
        # Grow the snake to its initial length
        for _ in range(initial_snake_length - 1):
            self.snake.grow()
            
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Game speed settings
        self.fps = 10  # Frames per second

    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for changing snake direction and quitting the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if self.game_over and event.key == pygame.K_SPACE:
                    # Restart the game if space is pressed after game over
                    self.restart_game()
                elif not self.game_over:
                    # Handle direction changes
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
        Update game state.
        
        Handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Update snake state
        self.snake.update()
        
        # Check for collisions
        snake_head = self.snake.head
        
        # Check wall collision
        if self.collision.check_wall_collision(snake_head):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_head, self.snake.segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(snake_head, self.food.position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10

    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score information.
        """
        # Fill screen with black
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
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ('quit' or 'game_over').
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(self.fps)
            
        pygame.quit()
        return "quit" if not self.game_over else "game_over"

    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        # Reset game state
        self.score = 0
        self.game_over = False
        
        # Reset snake
        initial_snake_pos = (self.grid_width // 2 * self.segment_size, 
                           self.grid_height // 2 * self.segment_size)
        self.snake = Snake(initial_snake_pos, self.segment_size)
        
        # Grow the snake to its initial length
        for _ in range(3 - 1):
            self.snake.grow()
            
        # Reset food
        self.food.generate_food()