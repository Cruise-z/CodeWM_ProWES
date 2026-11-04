"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class handles the game loop, input processing, updating game state,
    and rendering the game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each game element (snake segment, food) in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake((segment_size, segment_size), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Processes key presses to change the snake's direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in direction_map.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break  # Only process the first pressed direction key
                
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions, and
        handling food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake, 
                                                   (self.screen_width, self.screen_height)):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
            
    def render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color for snake
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw the food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color for food
            self.food.get_rect()
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            screen.blit(game_over_text, text_rect)
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                    
                # Handle key press for restarting after game over
                if event.type == pygame.KEYDOWN and self.game_over:
                    if event.key == pygame.K_SPACE:
                        # Reset game state
                        self.__init__(self.screen_width, self.screen_height, self.segment_size)
                        self.running = True
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render everything
            self.render(screen)
            
            # Update the display
            pygame.display.flip()
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        return "game_over"